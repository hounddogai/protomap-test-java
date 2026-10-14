package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;

/** A amortization batch as the amortization team keeps it. */
public final class AmortizationBatch {
    private String code;
    private final String title;
    private final String entityCode;
    private final String fiscalPeriod;
    private final String glAccount;
    private int capacity;
    private final double fxRate;
    private int revision;
    private final double ceiling;
    private final double principal;
    private final double discount;
    private AmortizationBatchStatus status;

    public AmortizationBatch(
            String code,
            String title,
            String entityCode,
            String fiscalPeriod,
            String glAccount,
            int capacity,
            double fxRate,
            int revision,
            double ceiling,
            double principal,
            double discount,
            AmortizationBatchStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.fiscalPeriod = fiscalPeriod;
        this.glAccount = glAccount;
        this.capacity = capacity;
        this.fxRate = fxRate;
        this.revision = revision;
        this.ceiling = ceiling;
        this.principal = principal;
        this.discount = discount;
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

    public String getEntityCode() {
        return entityCode;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getDiscount() {
        return discount;
    }

    public AmortizationBatchStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationBatchStatus status) {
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

    public boolean canMoveTo(AmortizationBatchStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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
                return next == AmortizationBatchStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((principal + discount) * 100.0) / 100.0;
    }

    public AmortizationBatch copy() {
        return new AmortizationBatch(
                code,
                title,
                entityCode,
                fiscalPeriod,
                glAccount,
                capacity,
                fxRate,
                revision,
                ceiling,
                principal,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
