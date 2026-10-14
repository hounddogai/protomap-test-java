package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;

/** One strict driver exception, with what the planners need to act on it. */
public final class StrictDriverException {
    private final String code;
    private final String name;
    private int startsAt;
    private final String segment;
    private final double approvalLimit;
    private final double weight;
    private StrictDriverExceptionStatus status;

    public StrictDriverException(
            String code,
            String name,
            int startsAt,
            String segment,
            double approvalLimit,
            double weight,
            StrictDriverExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.segment = segment;
        this.approvalLimit = approvalLimit;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getSegment() {
        return segment;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getWeight() {
        return weight;
    }

    public StrictDriverExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(StrictDriverExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictDriverExceptionStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == StrictDriverExceptionStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == StrictDriverExceptionStatus.SUSPENDED || next == StrictDriverExceptionStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictDriverExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict driver exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict driver exception", code);
    }

    public double weightedLoad() {
        return Math.round((weight - (double) startsAt) * 100.0) / 100.0;
    }

    public StrictDriverException copy() {
        return new StrictDriverException(code, name, startsAt, segment, approvalLimit, weight, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
