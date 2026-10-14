package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.text.Text;

/** A right of use notice. Its code is unique within a tenant. */
public final class RightOfUseNotice {
    private final String code;
    private final String label;
    private final double score;
    private final double principal;
    private final double cost;
    private RightOfUseNoticeStatus status;

    public RightOfUseNotice(
            String code,
            String label,
            double score,
            double principal,
            double cost,
            RightOfUseNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.principal = principal;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getCost() {
        return cost;
    }

    public RightOfUseNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseNoticeStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RightOfUseNoticeStatus.DONE || next == RightOfUseNoticeStatus.FAILED;
            }
            case RUNNING -> {
                return next == RightOfUseNoticeStatus.DONE || next == RightOfUseNoticeStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedVolume() {
        return Math.round((score + principal) * 100.0) / 100.0;
    }

    public RightOfUseNotice copy() {
        return new RightOfUseNotice(code, label, score, principal, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
