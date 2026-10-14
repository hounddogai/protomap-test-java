package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.text.Text;

/** The record of a lenient statutory return agreement and its current status. */
public final class LenientStatutoryReturnAgreement {
    private String code;
    private String name;
    private int quantity;
    private final String checksum;
    private final double budget;
    private final boolean approved;
    private LenientStatutoryReturnAgreementStatus status;

    public LenientStatutoryReturnAgreement(
            String code,
            String name,
            int quantity,
            String checksum,
            double budget,
            boolean approved,
            LenientStatutoryReturnAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.checksum = checksum;
        this.budget = budget;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getBudget() {
        return budget;
    }

    public boolean isApproved() {
        return approved;
    }

    public LenientStatutoryReturnAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(LenientStatutoryReturnAgreementStatus status) {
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

    public boolean canMoveTo(LenientStatutoryReturnAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LenientStatutoryReturnAgreementStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LenientStatutoryReturnAgreementStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientStatutoryReturnAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient statutory return agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedExposure() {
        return Math.round((budget + (double) quantity) * 100.0) / 100.0;
    }

    public LenientStatutoryReturnAgreement copy() {
        return new LenientStatutoryReturnAgreement(code, name, quantity, checksum, budget, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
