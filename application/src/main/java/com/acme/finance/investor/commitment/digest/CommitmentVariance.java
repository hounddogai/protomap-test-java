package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.text.Text;

/** A commitment variance. Its code is unique within a tenant. */
public final class CommitmentVariance {
    private final String code;
    private final String name;
    private final double ceiling;
    private final String unit;
    private final String checksum;
    private int startsAt;
    private final String contactEmail;
    private final String ledgerCode;
    private final String label;
    private final int priority;
    private CommitmentVarianceStatus status;

    public CommitmentVariance(
            String code,
            String name,
            double ceiling,
            String unit,
            String checksum,
            int startsAt,
            String contactEmail,
            String ledgerCode,
            String label,
            int priority,
            CommitmentVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.unit = unit;
        this.checksum = checksum;
        this.startsAt = startsAt;
        this.contactEmail = contactEmail;
        this.ledgerCode = ledgerCode;
        this.label = label;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public CommitmentVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CommitmentVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CommitmentVarianceStatus.REJECTED || next == CommitmentVarianceStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) priority + ceiling) * 100.0) / 100.0;
    }

    public CommitmentVariance copy() {
        return new CommitmentVariance(
                code,
                name,
                ceiling,
                unit,
                checksum,
                startsAt,
                contactEmail,
                ledgerCode,
                label,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
