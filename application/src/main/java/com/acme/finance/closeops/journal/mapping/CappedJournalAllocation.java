package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.text.Text;

/** A capped journal allocation. Its code is unique within a tenant. */
public final class CappedJournalAllocation {
    private final String code;
    private final String name;
    private final String description;
    private final String phone;
    private final int retries;
    private CappedJournalAllocationStatus status;

    public CappedJournalAllocation(
            String code,
            String name,
            String description,
            String phone,
            int retries,
            CappedJournalAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.phone = phone;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getPhone() {
        return phone;
    }

    public int getRetries() {
        return retries;
    }

    public CappedJournalAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(CappedJournalAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedJournalAllocationStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedJournalAllocationStatus.RUNNING || next == CappedJournalAllocationStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == CappedJournalAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedJournalAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped journal allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public CappedJournalAllocation copy() {
        return new CappedJournalAllocation(code, name, description, phone, retries, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
