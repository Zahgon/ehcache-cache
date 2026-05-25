/*
 *    Copyright 2010-2026 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       https://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package org.mybatis.caches.ehcache;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;

/**
 * The Class DummyReadWriteLock.
 *
 * @author Iwao AVE!
 */
class DummyReadWriteLock implements ReadWriteLock {

    /**
     * The lock.
     */
    private Lock lock = new DummyLock();

    @Override
    public Lock readLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Lock writeLock() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Class DummyLock.
     */
    static class DummyLock implements Lock {

        @Override
        public void lock() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void lockInterruptibly() throws InterruptedException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryLock() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean tryLock(long paramLong, TimeUnit paramTimeUnit) throws InterruptedException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void unlock() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Condition newCondition() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
