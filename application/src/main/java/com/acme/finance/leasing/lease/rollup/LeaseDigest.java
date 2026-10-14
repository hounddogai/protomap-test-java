package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.text.Text;

/** A lease digest as the lease team keeps it. */
public final class LeaseDigest {
    private final String code;
    private final String name;
    private int sequence;
    private final double interestRate;
    private final String channel;
    private String checksum;
    private final double ceiling;
    private LeaseDigestStatus status;

    public LeaseDigest(
            String code,
            String name,
            int sequence,
            double interestRate,
            String channel,
            String checksum,
            double ceiling,
            LeaseDigestStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.interestRate = interestRate;
        this.channel = channel;
        this.checksum = checksum;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getChannel() {
        return channel;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public LeaseDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LeaseDigestStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == LeaseDigestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LeaseDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lease digest", code);
    }

    public double effectiveLoad() {
        return Math.round((double) sequence * interestRate * 100.0) / 100.0;
    }

    public LeaseDigest copy() {
        return new LeaseDigest(code, name, sequence, interestRate, channel, checksum, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
