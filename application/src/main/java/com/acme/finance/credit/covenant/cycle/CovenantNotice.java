package com.acme.finance.credit.covenant.cycle;

import com.acme.finance.kit.text.Text;

/** One covenant notice, with what the planners need to act on it. */
public final class CovenantNotice {
    private final String code;
    private final String label;
    private final double principal;
    private final String category;
    private final String unit;
    private final String costCenter;
    private final String country;
    private CovenantNoticeStatus status;

    public CovenantNotice(
            String code,
            String label,
            double principal,
            String category,
            String unit,
            String costCenter,
            String country,
            CovenantNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.category = category;
        this.unit = unit;
        this.costCenter = costCenter;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCategory() {
        return category;
    }

    public String getUnit() {
        return unit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCountry() {
        return country;
    }

    public CovenantNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == CovenantNoticeStatus.REJECTED || next == CovenantNoticeStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == CovenantNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CovenantNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return principal;
    }

    public CovenantNotice copy() {
        return new CovenantNotice(code, label, principal, category, unit, costCenter, country, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
