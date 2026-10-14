package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.text.Text;

/** One purchase card template, with what the planners need to act on it. */
public final class PurchaseCardTemplate {
    private final String code;
    private final String label;
    private final double fxRate;
    private final double interestRate;
    private int version;
    private final String entityCode;
    private final String fiscalPeriod;
    private final String country;
    private final String summary;
    private PurchaseCardTemplateStatus status;

    public PurchaseCardTemplate(
            String code,
            String label,
            double fxRate,
            double interestRate,
            int version,
            String entityCode,
            String fiscalPeriod,
            String country,
            String summary,
            PurchaseCardTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.interestRate = interestRate;
        this.version = version;
        this.entityCode = entityCode;
        this.fiscalPeriod = fiscalPeriod;
        this.country = country;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCountry() {
        return country;
    }

    public String getSummary() {
        return summary;
    }

    public PurchaseCardTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardTemplateStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PurchaseCardTemplateStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PurchaseCardTemplateStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) version * fxRate * 100.0) / 100.0;
    }

    public PurchaseCardTemplate copy() {
        return new PurchaseCardTemplate(
                code,
                label,
                fxRate,
                interestRate,
                version,
                entityCode,
                fiscalPeriod,
                country,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
