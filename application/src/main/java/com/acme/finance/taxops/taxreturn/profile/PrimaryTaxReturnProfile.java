package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.text.Text;

/** A primary tax return profile. Its code is unique within a tenant. */
public final class PrimaryTaxReturnProfile {
    private final String code;
    private final String title;
    private final double threshold;
    private final String summary;
    private final double budget;
    private final double ratio;
    private final String category;
    private int endsAt;
    private final String counterparty;
    private final boolean visible;
    private PrimaryTaxReturnProfileStatus status;

    public PrimaryTaxReturnProfile(
            String code,
            String title,
            double threshold,
            String summary,
            double budget,
            double ratio,
            String category,
            int endsAt,
            String counterparty,
            boolean visible,
            PrimaryTaxReturnProfileStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.summary = summary;
        this.budget = budget;
        this.ratio = ratio;
        this.category = category;
        this.endsAt = endsAt;
        this.counterparty = counterparty;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCategory() {
        return category;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isVisible() {
        return visible;
    }

    public PrimaryTaxReturnProfileStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryTaxReturnProfileStatus status) {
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

    public boolean canMoveTo(PrimaryTaxReturnProfileStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PrimaryTaxReturnProfileStatus.REJECTED;
            }
            case REJECTED -> {
                return next == PrimaryTaxReturnProfileStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PrimaryTaxReturnProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary tax return profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "primary tax return profile", code);
    }

    public double effectiveLoad() {
        return Math.round((budget + ratio) * 100.0) / 100.0;
    }

    public PrimaryTaxReturnProfile copy() {
        return new PrimaryTaxReturnProfile(
                code,
                title,
                threshold,
                summary,
                budget,
                ratio,
                category,
                endsAt,
                counterparty,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
