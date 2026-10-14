package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.text.Text;

/** A adaptive purchase card exception. Its code is unique within a tenant. */
public final class AdaptivePurchaseCardException {
    private final String code;
    private String name;
    private final double interestRate;
    private String label;
    private String contactEmail;
    private double threshold;
    private final String ledgerCode;
    private final String costCenter;
    private final double fxRate;
    private AdaptivePurchaseCardExceptionStatus status;

    public AdaptivePurchaseCardException(
            String code,
            String name,
            double interestRate,
            String label,
            String contactEmail,
            double threshold,
            String ledgerCode,
            String costCenter,
            double fxRate,
            AdaptivePurchaseCardExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.label = label;
        this.contactEmail = contactEmail;
        this.threshold = threshold;
        this.ledgerCode = ledgerCode;
        this.costCenter = costCenter;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getFxRate() {
        return fxRate;
    }

    public AdaptivePurchaseCardExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePurchaseCardExceptionStatus status) {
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

    public boolean canMoveTo(AdaptivePurchaseCardExceptionStatus next) {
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
                return next == AdaptivePurchaseCardExceptionStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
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

    public void moveTo(AdaptivePurchaseCardExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive purchase card exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round((interestRate - threshold) * 100.0) / 100.0;
    }

    public AdaptivePurchaseCardException copy() {
        return new AdaptivePurchaseCardException(
                code,
                name,
                interestRate,
                label,
                contactEmail,
                threshold,
                ledgerCode,
                costCenter,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
