package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.kit.text.Text;

/** A payment schedule review. Its code is unique within a tenant. */
public final class PaymentScheduleReview {
    private String code;
    private final String title;
    private String channel;
    private final int sequence;
    private String source;
    private PaymentScheduleReviewStatus status;

    public PaymentScheduleReview(
            String code,
            String title,
            String channel,
            int sequence,
            String source,
            PaymentScheduleReviewStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.sequence = sequence;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getSequence() {
        return sequence;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public PaymentScheduleReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleReviewStatus status) {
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

    public boolean canMoveTo(PaymentScheduleReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PaymentScheduleReviewStatus.COMPLETED || next == PaymentScheduleReviewStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == PaymentScheduleReviewStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == PaymentScheduleReviewStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "payment schedule review", code);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public PaymentScheduleReview copy() {
        return new PaymentScheduleReview(code, title, channel, sequence, source, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
