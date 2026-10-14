package com.acme.finance.investor.capitalcall.tier;

import com.acme.finance.kit.text.Text;

/** One capital call template, with what the planners need to act on it. */
public final class CapitalCallTemplate {
    private final String code;
    private final String label;
    private final boolean approved;
    private String externalRef;
    private int updatedAt;
    private double minimum;
    private String fiscalPeriod;
    private final String reviewer;
    private final String title;
    private double budget;
    private CapitalCallTemplateStatus status;

    public CapitalCallTemplate(
            String code,
            String label,
            boolean approved,
            String externalRef,
            int updatedAt,
            double minimum,
            String fiscalPeriod,
            String reviewer,
            String title,
            double budget,
            CapitalCallTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.externalRef = externalRef;
        this.updatedAt = updatedAt;
        this.minimum = minimum;
        this.fiscalPeriod = fiscalPeriod;
        this.reviewer = reviewer;
        this.title = title;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public CapitalCallTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round((budget - (double) updatedAt) * 100.0) / 100.0;
    }

    public CapitalCallTemplate copy() {
        return new CapitalCallTemplate(
                code,
                label,
                approved,
                externalRef,
                updatedAt,
                minimum,
                fiscalPeriod,
                reviewer,
                title,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
