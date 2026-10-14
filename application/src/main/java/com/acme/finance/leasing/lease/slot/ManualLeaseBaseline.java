package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.text.Text;

/** A manual lease baseline. Its code is unique within a tenant. */
public final class ManualLeaseBaseline {
    private final String code;
    private String name;
    private final String channel;
    private final String notes;
    private final int batchSize;
    private ManualLeaseBaselineStatus status;

    public ManualLeaseBaseline(
            String code,
            String name,
            String channel,
            String notes,
            int batchSize,
            ManualLeaseBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.notes = notes;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public ManualLeaseBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLeaseBaselineStatus status) {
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

    public boolean canMoveTo(ManualLeaseBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ManualLeaseBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualLeaseBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual lease baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public ManualLeaseBaseline copy() {
        return new ManualLeaseBaseline(code, name, channel, notes, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
