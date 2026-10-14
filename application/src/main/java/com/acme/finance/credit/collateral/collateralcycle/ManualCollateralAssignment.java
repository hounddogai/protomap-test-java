package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;

/** The record of a manual collateral assignment and its current status. */
public final class ManualCollateralAssignment {
    private final String code;
    private final String title;
    private final String category;
    private final double approvalLimit;
    private final double minimum;
    private ManualCollateralAssignmentStatus status;

    public ManualCollateralAssignment(
            String code,
            String title,
            String category,
            double approvalLimit,
            double minimum,
            ManualCollateralAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.approvalLimit = approvalLimit;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getMinimum() {
        return minimum;
    }

    public ManualCollateralAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCollateralAssignmentStatus status) {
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

    public boolean canMoveTo(ManualCollateralAssignmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ManualCollateralAssignmentStatus.VALIDATED || next == ManualCollateralAssignmentStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == ManualCollateralAssignmentStatus.RETIRED;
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

    public void moveTo(ManualCollateralAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual collateral assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round((approvalLimit + minimum) * 100.0) / 100.0;
    }

    public ManualCollateralAssignment copy() {
        return new ManualCollateralAssignment(code, title, category, approvalLimit, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
