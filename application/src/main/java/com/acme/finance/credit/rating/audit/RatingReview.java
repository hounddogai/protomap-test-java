package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;

/** One rating review, with what the planners need to act on it. */
public final class RatingReview {
    private final String code;
    private final String name;
    private final String region;
    private final double minimum;
    private final String invoiceRef;
    private int endsAt;
    private final double principal;
    private final String channel;
    private final String phone;
    private final double amount;
    private RatingReviewStatus status;

    public RatingReview(
            String code,
            String name,
            String region,
            double minimum,
            String invoiceRef,
            int endsAt,
            double principal,
            String channel,
            String phone,
            double amount,
            RatingReviewStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.minimum = minimum;
        this.invoiceRef = invoiceRef;
        this.endsAt = endsAt;
        this.principal = principal;
        this.channel = channel;
        this.phone = phone;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChannel() {
        return channel;
    }

    public String getPhone() {
        return phone;
    }

    public double getAmount() {
        return amount;
    }

    public RatingReviewStatus getStatus() {
        return status;
    }

    public void setStatus(RatingReviewStatus status) {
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

    public boolean canMoveTo(RatingReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == RatingReviewStatus.COMPLETED || next == RatingReviewStatus.CANCELLED;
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

    public void moveTo(RatingReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rating review", code);
    }

    public double projectedVolume() {
        return Math.round(((double) endsAt - amount) * 100.0) / 100.0;
    }

    public RatingReview copy() {
        return new RatingReview(
                code,
                name,
                region,
                minimum,
                invoiceRef,
                endsAt,
                principal,
                channel,
                phone,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
