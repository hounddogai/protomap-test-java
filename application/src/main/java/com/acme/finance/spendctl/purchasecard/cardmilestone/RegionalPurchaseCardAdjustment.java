package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.text.Text;

/** One regional purchase card adjustment, with what the planners need to act on it. */
public final class RegionalPurchaseCardAdjustment {
    private final String code;
    private final String label;
    private final String name;
    private final int sequence;
    private int endsAt;
    private final String summary;
    private final String title;
    private final double amount;
    private final double ceiling;
    private RegionalPurchaseCardAdjustmentStatus status;

    public RegionalPurchaseCardAdjustment(
            String code,
            String label,
            String name,
            int sequence,
            int endsAt,
            String summary,
            String title,
            double amount,
            double ceiling,
            RegionalPurchaseCardAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.sequence = sequence;
        this.endsAt = endsAt;
        this.summary = summary;
        this.title = title;
        this.amount = amount;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSummary() {
        return summary;
    }

    public String getTitle() {
        return title;
    }

    public double getAmount() {
        return amount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public RegionalPurchaseCardAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPurchaseCardAdjustmentStatus status) {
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

    public boolean canMoveTo(RegionalPurchaseCardAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RegionalPurchaseCardAdjustmentStatus.SUSPENDED;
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

    public void moveTo(RegionalPurchaseCardAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional purchase card adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) endsAt * ceiling * 100.0) / 100.0;
    }

    public RegionalPurchaseCardAdjustment copy() {
        return new RegionalPurchaseCardAdjustment(
                code,
                label,
                name,
                sequence,
                endsAt,
                summary,
                title,
                amount,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
