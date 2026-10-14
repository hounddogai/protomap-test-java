package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;

/** A spend limit agreement as the spend limit team keeps it. */
public final class SpendLimitAgreement {
    private final String code;
    private String label;
    private final double margin;
    private String name;
    private final boolean pinned;
    private SpendLimitAgreementStatus status;

    public SpendLimitAgreement(
            String code,
            String label,
            double margin,
            String name,
            boolean pinned,
            SpendLimitAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.name = name;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMargin() {
        return margin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SpendLimitAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == SpendLimitAgreementStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == SpendLimitAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return margin;
    }

    public SpendLimitAgreement copy() {
        return new SpendLimitAgreement(code, label, margin, name, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
