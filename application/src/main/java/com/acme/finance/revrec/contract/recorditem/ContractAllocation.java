package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.text.Text;

/** One contract allocation, with what the planners need to act on it. */
public final class ContractAllocation {
    private String code;
    private final String title;
    private int updatedAt;
    private final String country;
    private final String label;
    private final boolean visible;
    private final String contactEmail;
    private double budget;
    private final int capacity;
    private final double approvalLimit;
    private ContractAllocationStatus status;

    public ContractAllocation(
            String code,
            String title,
            int updatedAt,
            String country,
            String label,
            boolean visible,
            String contactEmail,
            double budget,
            int capacity,
            double approvalLimit,
            ContractAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.country = country;
        this.label = label;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.budget = budget;
        this.capacity = capacity;
        this.approvalLimit = approvalLimit;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCountry() {
        return country;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ContractAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ContractAllocationStatus status) {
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

    public boolean canMoveTo(ContractAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ContractAllocationStatus.REJECTED || next == ContractAllocationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ContractAllocationStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ContractAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double netTotal() {
        return Math.round(approvalLimit * (double) capacity * 100.0) / 100.0;
    }

    public ContractAllocation copy() {
        return new ContractAllocation(
                code,
                title,
                updatedAt,
                country,
                label,
                visible,
                contactEmail,
                budget,
                capacity,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
