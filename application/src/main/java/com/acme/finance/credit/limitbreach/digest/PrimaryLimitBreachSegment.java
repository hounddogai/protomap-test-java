package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.text.Text;

/** One primary limit breach segment, with what the planners need to act on it. */
public final class PrimaryLimitBreachSegment {
    private String code;
    private String name;
    private String fiscalPeriod;
    private int createdAt;
    private final int sequence;
    private PrimaryLimitBreachSegmentStatus status;

    public PrimaryLimitBreachSegment(
            String code,
            String name,
            String fiscalPeriod,
            int createdAt,
            int sequence,
            PrimaryLimitBreachSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.createdAt = createdAt;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getSequence() {
        return sequence;
    }

    public PrimaryLimitBreachSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryLimitBreachSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryLimitBreachSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryLimitBreachSegmentStatus.VALIDATED || next == PrimaryLimitBreachSegmentStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == PrimaryLimitBreachSegmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryLimitBreachSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary limit breach segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary limit breach segment", code);
    }

    public double effectiveTotal() {
        return Math.round(((double) createdAt + (double) sequence) * 100.0) / 100.0;
    }

    public PrimaryLimitBreachSegment copy() {
        return new PrimaryLimitBreachSegment(code, name, fiscalPeriod, createdAt, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
