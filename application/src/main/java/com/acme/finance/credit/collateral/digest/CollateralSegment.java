package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;

/** A collateral segment as the collateral team keeps it. */
public final class CollateralSegment {
    private String code;
    private final String title;
    private final boolean visible;
    private String reviewer;
    private final double amount;
    private final double maximum;
    private int durationMinutes;
    private final double taxRate;
    private String contactEmail;
    private final int limit;
    private final boolean pinned;
    private CollateralSegmentStatus status;

    public CollateralSegment(
            String code,
            String title,
            boolean visible,
            String reviewer,
            double amount,
            double maximum,
            int durationMinutes,
            double taxRate,
            String contactEmail,
            int limit,
            boolean pinned,
            CollateralSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.reviewer = reviewer;
        this.amount = amount;
        this.maximum = maximum;
        this.durationMinutes = durationMinutes;
        this.taxRate = taxRate;
        this.contactEmail = contactEmail;
        this.limit = limit;
        this.pinned = pinned;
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

    public boolean isVisible() {
        return visible;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public CollateralSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralSegmentStatus status) {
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

    public boolean canMoveTo(CollateralSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CollateralSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netTotal() {
        return Math.round(amount * maximum * 100.0) / 100.0;
    }

    public CollateralSegment copy() {
        return new CollateralSegment(
                code,
                title,
                visible,
                reviewer,
                amount,
                maximum,
                durationMinutes,
                taxRate,
                contactEmail,
                limit,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
