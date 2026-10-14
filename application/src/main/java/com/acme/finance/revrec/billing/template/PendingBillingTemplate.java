package com.acme.finance.revrec.billing.template;

import com.acme.finance.kit.text.Text;

/** The record of a pending billing template and its current status. */
public final class PendingBillingTemplate {
    private final String code;
    private final String title;
    private int createdAt;
    private final String reviewer;
    private final String region;
    private final int quantity;
    private PendingBillingTemplateStatus status;

    public PendingBillingTemplate(
            String code,
            String title,
            int createdAt,
            String reviewer,
            String region,
            int quantity,
            PendingBillingTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.region = region;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getRegion() {
        return region;
    }

    public int getQuantity() {
        return quantity;
    }

    public PendingBillingTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PendingBillingTemplateStatus status) {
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

    public boolean canMoveTo(PendingBillingTemplateStatus next) {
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
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PendingBillingTemplateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingBillingTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending billing template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round(((double) createdAt - (double) quantity) * 100.0) / 100.0;
    }

    public PendingBillingTemplate copy() {
        return new PendingBillingTemplate(code, title, createdAt, reviewer, region, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
