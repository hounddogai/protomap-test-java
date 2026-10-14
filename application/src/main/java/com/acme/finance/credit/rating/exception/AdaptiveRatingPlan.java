package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.text.Text;

/** A adaptive rating plan. Its code is unique within a tenant. */
public final class AdaptiveRatingPlan {
    private final String code;
    private final String title;
    private String category;
    private final int batchSize;
    private final int graceDays;
    private String glAccount;
    private final String segment;
    private double taxRate;
    private final double budget;
    private final String invoiceRef;
    private final double floorValue;
    private AdaptiveRatingPlanStatus status;

    public AdaptiveRatingPlan(
            String code,
            String title,
            String category,
            int batchSize,
            int graceDays,
            String glAccount,
            String segment,
            double taxRate,
            double budget,
            String invoiceRef,
            double floorValue,
            AdaptiveRatingPlanStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.batchSize = batchSize;
        this.graceDays = graceDays;
        this.glAccount = glAccount;
        this.segment = segment;
        this.taxRate = taxRate;
        this.budget = budget;
        this.invoiceRef = invoiceRef;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getSegment() {
        return segment;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getBudget() {
        return budget;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AdaptiveRatingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRatingPlanStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveRatingPlanStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AdaptiveRatingPlanStatus.RESOLVED || next == AdaptiveRatingPlanStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AdaptiveRatingPlanStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveRatingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive rating plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedTotal() {
        return Math.round(((double) batchSize + budget) * 100.0) / 100.0;
    }

    public AdaptiveRatingPlan copy() {
        return new AdaptiveRatingPlan(
                code,
                title,
                category,
                batchSize,
                graceDays,
                glAccount,
                segment,
                taxRate,
                budget,
                invoiceRef,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
