package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.text.Text;

/** One elimination score, with what the planners need to act on it. */
public final class EliminationScore {
    private final String code;
    private String title;
    private final double exposure;
    private double taxRate;
    private String costCenter;
    private int tenorDays;
    private String entityCode;
    private EliminationScoreStatus status;

    public EliminationScore(
            String code,
            String title,
            double exposure,
            double taxRate,
            String costCenter,
            int tenorDays,
            String entityCode,
            EliminationScoreStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.taxRate = taxRate;
        this.costCenter = costCenter;
        this.tenorDays = tenorDays;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getExposure() {
        return exposure;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public EliminationScoreStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationScoreStatus status) {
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

    public boolean canMoveTo(EliminationScoreStatus next) {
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
                return next == EliminationScoreStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == EliminationScoreStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(EliminationScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round((exposure + (double) tenorDays) * 100.0) / 100.0;
    }

    public EliminationScore copy() {
        return new EliminationScore(code, title, exposure, taxRate, costCenter, tenorDays, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
