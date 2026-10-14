package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.text.Text;

/** A batched payment schedule manifest as the payment schedule team keeps it. */
public final class BatchedPaymentScheduleManifest {
    private final String code;
    private final String title;
    private double amount;
    private final boolean visible;
    private double discount;
    private final int limit;
    private final int graceDays;
    private String segment;
    private final boolean approved;
    private BatchedPaymentScheduleManifestStatus status;

    public BatchedPaymentScheduleManifest(
            String code,
            String title,
            double amount,
            boolean visible,
            double discount,
            int limit,
            int graceDays,
            String segment,
            boolean approved,
            BatchedPaymentScheduleManifestStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.visible = visible;
        this.discount = discount;
        this.limit = limit;
        this.graceDays = graceDays;
        this.segment = segment;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getLimit() {
        return limit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public boolean isApproved() {
        return approved;
    }

    public BatchedPaymentScheduleManifestStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPaymentScheduleManifestStatus status) {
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

    public boolean canMoveTo(BatchedPaymentScheduleManifestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == BatchedPaymentScheduleManifestStatus.PUBLISHED || next == BatchedPaymentScheduleManifestStatus.RETIRED;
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

    public void moveTo(BatchedPaymentScheduleManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched payment schedule manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round(((double) limit + amount) * 100.0) / 100.0;
    }

    public BatchedPaymentScheduleManifest copy() {
        return new BatchedPaymentScheduleManifest(
                code,
                title,
                amount,
                visible,
                discount,
                limit,
                graceDays,
                segment,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
