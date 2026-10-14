package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;

/** A provision notice. Its code is unique within a tenant. */
public final class ProvisionNotice {
    private String code;
    private String label;
    private final int attempts;
    private double cost;
    private final int limit;
    private final boolean visible;
    private ProvisionNoticeStatus status;

    public ProvisionNotice(
            String code,
            String label,
            int attempts,
            double cost,
            int limit,
            boolean visible,
            ProvisionNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.cost = cost;
        this.limit = limit;
        this.visible = visible;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isVisible() {
        return visible;
    }

    public ProvisionNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionNoticeStatus status) {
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

    public boolean canMoveTo(ProvisionNoticeStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ProvisionNoticeStatus.IN_REVIEW || next == ProvisionNoticeStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ProvisionNoticeStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ProvisionNoticeStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round((cost - (double) attempts) * 100.0) / 100.0;
    }

    public ProvisionNotice copy() {
        return new ProvisionNotice(code, label, attempts, cost, limit, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
