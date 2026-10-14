package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.text.Text;

/** A manual capital call agreement as the capital call team keeps it. */
public final class ManualCapitalCallAgreement {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final int tenorDays;
    private final double exposure;
    private ManualCapitalCallAgreementStatus status;

    public ManualCapitalCallAgreement(
            String code,
            String label,
            String fiscalPeriod,
            int tenorDays,
            double exposure,
            ManualCapitalCallAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.tenorDays = tenorDays;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getExposure() {
        return exposure;
    }

    public ManualCapitalCallAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCapitalCallAgreementStatus status) {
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

    public boolean canMoveTo(ManualCapitalCallAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == ManualCapitalCallAgreementStatus.STOPPED;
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

    public void moveTo(ManualCapitalCallAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual capital call agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedTotal() {
        return Math.round((double) tenorDays * exposure * 100.0) / 100.0;
    }

    public ManualCapitalCallAgreement copy() {
        return new ManualCapitalCallAgreement(code, label, fiscalPeriod, tenorDays, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
