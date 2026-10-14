package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;

/** A nav estimate as the nav team keeps it. */
public final class NavEstimate {
    private final String code;
    private final String name;
    private String contactEmail;
    private double budget;
    private final double approvalLimit;
    private int version;
    private String phone;
    private NavEstimateStatus status;

    public NavEstimate(
            String code,
            String name,
            String contactEmail,
            double budget,
            double approvalLimit,
            int version,
            String phone,
            NavEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.budget = budget;
        this.approvalLimit = approvalLimit;
        this.version = version;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public NavEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(NavEstimateStatus status) {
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

    public boolean canMoveTo(NavEstimateStatus next) {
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
                return next == NavEstimateStatus.REJECTED || next == NavEstimateStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == NavEstimateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(NavEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((budget - approvalLimit) * 100.0) / 100.0;
    }

    public NavEstimate copy() {
        return new NavEstimate(code, name, contactEmail, budget, approvalLimit, version, phone, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
