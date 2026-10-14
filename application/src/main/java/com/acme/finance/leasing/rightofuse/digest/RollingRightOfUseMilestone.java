package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.text.Text;

/** One rolling right of use milestone, with what the planners need to act on it. */
public final class RollingRightOfUseMilestone {
    private String code;
    private final String label;
    private final double budget;
    private final double principal;
    private String source;
    private String reviewer;
    private RollingRightOfUseMilestoneStatus status;

    public RollingRightOfUseMilestone(
            String code,
            String label,
            double budget,
            double principal,
            String source,
            String reviewer,
            RollingRightOfUseMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.principal = principal;
        this.source = source;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public RollingRightOfUseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RollingRightOfUseMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingRightOfUseMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RollingRightOfUseMilestoneStatus.GRANTED || next == RollingRightOfUseMilestoneStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == RollingRightOfUseMilestoneStatus.REVOKED || next == RollingRightOfUseMilestoneStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == RollingRightOfUseMilestoneStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingRightOfUseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling right of use milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netLoad() {
        return Math.round((budget + principal) * 100.0) / 100.0;
    }

    public RollingRightOfUseMilestone copy() {
        return new RollingRightOfUseMilestone(code, label, budget, principal, source, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
