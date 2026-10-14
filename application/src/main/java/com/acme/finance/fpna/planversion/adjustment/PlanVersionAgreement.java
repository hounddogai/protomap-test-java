package com.acme.finance.fpna.planversion.adjustment;

import com.acme.finance.kit.text.Text;

/** A plan version agreement. Its code is unique within a tenant. */
public final class PlanVersionAgreement {
    private final String code;
    private String title;
    private final String summary;
    private final int durationMinutes;
    private final double approvalLimit;
    private double weight;
    private String ledgerCode;
    private final String country;
    private PlanVersionAgreementStatus status;

    public PlanVersionAgreement(
            String code,
            String title,
            String summary,
            int durationMinutes,
            double approvalLimit,
            double weight,
            String ledgerCode,
            String country,
            PlanVersionAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.durationMinutes = durationMinutes;
        this.approvalLimit = approvalLimit;
        this.weight = weight;
        this.ledgerCode = ledgerCode;
        this.country = country;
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

    public String getSummary() {
        return summary;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getCountry() {
        return country;
    }

    public PlanVersionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionAgreementStatus status) {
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

    public boolean canMoveTo(PlanVersionAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PlanVersionAgreementStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round((approvalLimit + weight) * 100.0) / 100.0;
    }

    public PlanVersionAgreement copy() {
        return new PlanVersionAgreement(
                code,
                title,
                summary,
                durationMinutes,
                approvalLimit,
                weight,
                ledgerCode,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
