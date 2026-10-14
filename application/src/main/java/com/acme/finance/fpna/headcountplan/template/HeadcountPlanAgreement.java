package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.text.Text;

/** A headcount plan agreement as the headcount plan team keeps it. */
public final class HeadcountPlanAgreement {
    private final String code;
    private final String name;
    private final double weight;
    private final String phone;
    private final boolean visible;
    private int endsAt;
    private final double principal;
    private final String fiscalPeriod;
    private final double approvalLimit;
    private HeadcountPlanAgreementStatus status;

    public HeadcountPlanAgreement(
            String code,
            String name,
            double weight,
            String phone,
            boolean visible,
            int endsAt,
            double principal,
            String fiscalPeriod,
            double approvalLimit,
            HeadcountPlanAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.phone = phone;
        this.visible = visible;
        this.endsAt = endsAt;
        this.principal = principal;
        this.fiscalPeriod = fiscalPeriod;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public HeadcountPlanAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanAgreementStatus status) {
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

    public boolean canMoveTo(HeadcountPlanAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == HeadcountPlanAgreementStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == HeadcountPlanAgreementStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round((double) endsAt * principal * 100.0) / 100.0;
    }

    public HeadcountPlanAgreement copy() {
        return new HeadcountPlanAgreement(
                code,
                name,
                weight,
                phone,
                visible,
                endsAt,
                principal,
                fiscalPeriod,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
