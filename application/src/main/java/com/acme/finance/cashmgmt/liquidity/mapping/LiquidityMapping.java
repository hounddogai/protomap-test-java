package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.text.Text;

/** A liquidity mapping. Its code is unique within a tenant. */
public final class LiquidityMapping {
    private String code;
    private final String title;
    private String costCenter;
    private final double principal;
    private final String externalRef;
    private final String notes;
    private final double ratio;
    private LiquidityMappingStatus status;

    public LiquidityMapping(
            String code,
            String title,
            String costCenter,
            double principal,
            String externalRef,
            String notes,
            double ratio,
            LiquidityMappingStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.principal = principal;
        this.externalRef = externalRef;
        this.notes = notes;
        this.ratio = ratio;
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

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getNotes() {
        return notes;
    }

    public double getRatio() {
        return ratio;
    }

    public LiquidityMappingStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityMappingStatus status) {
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

    public boolean canMoveTo(LiquidityMappingStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LiquidityMappingStatus.IN_REVIEW || next == LiquidityMappingStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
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
                return next == LiquidityMappingStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedExposure() {
        return Math.round((principal - ratio) * 100.0) / 100.0;
    }

    public LiquidityMapping copy() {
        return new LiquidityMapping(code, title, costCenter, principal, externalRef, notes, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
