package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;

/** A capped plan version item. Its code is unique within a tenant. */
public final class CappedPlanVersionItem {
    private final String code;
    private String label;
    private double principal;
    private final String glAccount;
    private final String source;
    private final String region;
    private final double rate;
    private CappedPlanVersionItemStatus status;

    public CappedPlanVersionItem(
            String code,
            String label,
            double principal,
            String glAccount,
            String source,
            String region,
            double rate,
            CappedPlanVersionItemStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.glAccount = glAccount;
        this.source = source;
        this.region = region;
        this.rate = rate;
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

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSource() {
        return source;
    }

    public String getRegion() {
        return region;
    }

    public double getRate() {
        return rate;
    }

    public CappedPlanVersionItemStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPlanVersionItemStatus status) {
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

    public boolean canMoveTo(CappedPlanVersionItemStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CappedPlanVersionItemStatus.VALIDATED || next == CappedPlanVersionItemStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == CappedPlanVersionItemStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CappedPlanVersionItemStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedPlanVersionItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped plan version item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped plan version item", code);
    }

    public double adjustedLoad() {
        return Math.round(rate * principal * 100.0) / 100.0;
    }

    public CappedPlanVersionItem copy() {
        return new CappedPlanVersionItem(code, label, principal, glAccount, source, region, rate, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
