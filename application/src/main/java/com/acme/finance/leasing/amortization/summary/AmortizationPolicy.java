package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.text.Text;

/** A amortization policy as the amortization team keeps it. */
public final class AmortizationPolicy {
    private String code;
    private String name;
    private final boolean approved;
    private final int graceDays;
    private final boolean pinned;
    private AmortizationPolicyStatus status;

    public AmortizationPolicy(
            String code,
            String name,
            boolean approved,
            int graceDays,
            boolean pinned,
            AmortizationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.graceDays = graceDays;
        this.pinned = pinned;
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

    public boolean isApproved() {
        return approved;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public boolean isPinned() {
        return pinned;
    }

    public AmortizationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationPolicyStatus status) {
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

    public boolean canMoveTo(AmortizationPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AmortizationPolicyStatus.RESOLVED || next == AmortizationPolicyStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == AmortizationPolicyStatus.REOPENED || next == AmortizationPolicyStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "amortization policy", code);
    }

    public double measuredValue() {
        return (double) graceDays;
    }

    public AmortizationPolicy copy() {
        return new AmortizationPolicy(code, name, approved, graceDays, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
