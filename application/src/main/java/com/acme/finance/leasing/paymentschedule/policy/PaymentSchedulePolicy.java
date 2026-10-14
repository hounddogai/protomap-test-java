package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.text.Text;

/** One payment schedule policy, with what the planners need to act on it. */
public final class PaymentSchedulePolicy {
    private final String code;
    private final String title;
    private final String source;
    private final double maximum;
    private final String region;
    private final int batchSize;
    private PaymentSchedulePolicyStatus status;

    public PaymentSchedulePolicy(
            String code,
            String title,
            String source,
            double maximum,
            String region,
            int batchSize,
            PaymentSchedulePolicyStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.maximum = maximum;
        this.region = region;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSource() {
        return source;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getRegion() {
        return region;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public PaymentSchedulePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentSchedulePolicyStatus status) {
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

    public boolean canMoveTo(PaymentSchedulePolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PaymentSchedulePolicyStatus.SCHEDULED || next == PaymentSchedulePolicyStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PaymentSchedulePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round((maximum - (double) batchSize) * 100.0) / 100.0;
    }

    public PaymentSchedulePolicy copy() {
        return new PaymentSchedulePolicy(code, title, source, maximum, region, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
