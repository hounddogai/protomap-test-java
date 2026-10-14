package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.text.Text;

/** One manual policy breach assignment, with what the planners need to act on it. */
public final class ManualPolicyBreachAssignment {
    private final String code;
    private final String name;
    private final String externalRef;
    private final double ratio;
    private final String source;
    private final String glAccount;
    private final String ownerId;
    private final String label;
    private final double threshold;
    private ManualPolicyBreachAssignmentStatus status;

    public ManualPolicyBreachAssignment(
            String code,
            String name,
            String externalRef,
            double ratio,
            String source,
            String glAccount,
            String ownerId,
            String label,
            double threshold,
            ManualPolicyBreachAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.ratio = ratio;
        this.source = source;
        this.glAccount = glAccount;
        this.ownerId = ownerId;
        this.label = label;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getRatio() {
        return ratio;
    }

    public String getSource() {
        return source;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public ManualPolicyBreachAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPolicyBreachAssignmentStatus status) {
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

    public boolean canMoveTo(ManualPolicyBreachAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ManualPolicyBreachAssignmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ManualPolicyBreachAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual policy breach assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual policy breach assignment", code);
    }

    public double projectedLoad() {
        return Math.round((ratio - threshold) * 100.0) / 100.0;
    }

    public ManualPolicyBreachAssignment copy() {
        return new ManualPolicyBreachAssignment(
                code,
                name,
                externalRef,
                ratio,
                source,
                glAccount,
                ownerId,
                label,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
