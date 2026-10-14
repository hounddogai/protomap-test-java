package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.text.Text;

/** One purchase card score, with what the planners need to act on it. */
public final class PurchaseCardScore {
    private final String code;
    private final String title;
    private String description;
    private String externalRef;
    private int endsAt;
    private final String fiscalPeriod;
    private final String counterparty;
    private final String reviewer;
    private final boolean pinned;
    private final double minimum;
    private double maximum;
    private PurchaseCardScoreStatus status;

    public PurchaseCardScore(
            String code,
            String title,
            String description,
            String externalRef,
            int endsAt,
            String fiscalPeriod,
            String counterparty,
            String reviewer,
            boolean pinned,
            double minimum,
            double maximum,
            PurchaseCardScoreStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.externalRef = externalRef;
        this.endsAt = endsAt;
        this.fiscalPeriod = fiscalPeriod;
        this.counterparty = counterparty;
        this.reviewer = reviewer;
        this.pinned = pinned;
        this.minimum = minimum;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public PurchaseCardScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardScoreStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedVolume() {
        return Math.round((maximum + (double) endsAt) * 100.0) / 100.0;
    }

    public PurchaseCardScore copy() {
        return new PurchaseCardScore(
                code,
                title,
                description,
                externalRef,
                endsAt,
                fiscalPeriod,
                counterparty,
                reviewer,
                pinned,
                minimum,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
