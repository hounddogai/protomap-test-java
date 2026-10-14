package com.acme.finance.credit.creditline.linemilestone;

import com.acme.finance.kit.text.Text;

/** A fallback credit line milestone as the credit line team keeps it. */
public final class FallbackCreditLineMilestone {
    private String code;
    private final String label;
    private final boolean approved;
    private int endsAt;
    private double taxRate;
    private String country;
    private String title;
    private FallbackCreditLineMilestoneStatus status;

    public FallbackCreditLineMilestone(
            String code,
            String label,
            boolean approved,
            int endsAt,
            double taxRate,
            String country,
            String title,
            FallbackCreditLineMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.endsAt = endsAt;
        this.taxRate = taxRate;
        this.country = country;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public FallbackCreditLineMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCreditLineMilestoneStatus status) {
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

    public boolean canMoveTo(FallbackCreditLineMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FallbackCreditLineMilestoneStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackCreditLineMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback credit line milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round(taxRate * (double) endsAt * 100.0) / 100.0;
    }

    public FallbackCreditLineMilestone copy() {
        return new FallbackCreditLineMilestone(code, label, approved, endsAt, taxRate, country, title, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
