package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.kit.text.Text;

/** A primary standalone price target. Its code is unique within a tenant. */
public final class PrimaryStandalonePriceTarget {
    private final String code;
    private final String title;
    private final int sequence;
    private final int limit;
    private final String summary;
    private final int quantity;
    private final double maximum;
    private final double amount;
    private PrimaryStandalonePriceTargetStatus status;

    public PrimaryStandalonePriceTarget(
            String code,
            String title,
            int sequence,
            int limit,
            String summary,
            int quantity,
            double maximum,
            double amount,
            PrimaryStandalonePriceTargetStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.limit = limit;
        this.summary = summary;
        this.quantity = quantity;
        this.maximum = maximum;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public int getLimit() {
        return limit;
    }

    public String getSummary() {
        return summary;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getAmount() {
        return amount;
    }

    public PrimaryStandalonePriceTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryStandalonePriceTargetStatus status) {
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

    public boolean canMoveTo(PrimaryStandalonePriceTargetStatus next) {
        switch (status) {
            case NEW -> {
                return next == PrimaryStandalonePriceTargetStatus.RUNNING;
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
                return next == PrimaryStandalonePriceTargetStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryStandalonePriceTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary standalone price target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round(((double) sequence + (double) limit) * 100.0) / 100.0;
    }

    public PrimaryStandalonePriceTarget copy() {
        return new PrimaryStandalonePriceTarget(
                code,
                title,
                sequence,
                limit,
                summary,
                quantity,
                maximum,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
