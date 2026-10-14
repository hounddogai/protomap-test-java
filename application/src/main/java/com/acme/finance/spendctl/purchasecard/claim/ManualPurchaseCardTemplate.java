package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;

/** The record of a manual purchase card template and its current status. */
public final class ManualPurchaseCardTemplate {
    private final String code;
    private String label;
    private final String externalRef;
    private String currency;
    private final double approvalLimit;
    private final String fiscalPeriod;
    private final int retries;
    private final int valueDate;
    private final double budget;
    private ManualPurchaseCardTemplateStatus status;

    public ManualPurchaseCardTemplate(
            String code,
            String label,
            String externalRef,
            String currency,
            double approvalLimit,
            String fiscalPeriod,
            int retries,
            int valueDate,
            double budget,
            ManualPurchaseCardTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.currency = currency;
        this.approvalLimit = approvalLimit;
        this.fiscalPeriod = fiscalPeriod;
        this.retries = retries;
        this.valueDate = valueDate;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getRetries() {
        return retries;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getBudget() {
        return budget;
    }

    public ManualPurchaseCardTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPurchaseCardTemplateStatus status) {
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

    public boolean canMoveTo(ManualPurchaseCardTemplateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ManualPurchaseCardTemplateStatus.DONE || next == ManualPurchaseCardTemplateStatus.FAILED;
            }
            case DONE -> {
                return next == ManualPurchaseCardTemplateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ManualPurchaseCardTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual purchase card template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round(budget * approvalLimit * 100.0) / 100.0;
    }

    public ManualPurchaseCardTemplate copy() {
        return new ManualPurchaseCardTemplate(
                code,
                label,
                externalRef,
                currency,
                approvalLimit,
                fiscalPeriod,
                retries,
                valueDate,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
