package com.acme.finance.taxops.provision.window;

import com.acme.finance.kit.text.Text;

/** The record of a provision policy and its current status. */
public final class ProvisionPolicy {
    private final String code;
    private final String title;
    private final double discount;
    private final int quantity;
    private final int windowDays;
    private ProvisionPolicyStatus status;

    public ProvisionPolicy(
            String code,
            String title,
            double discount,
            int quantity,
            int windowDays,
            ProvisionPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.quantity = quantity;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public ProvisionPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionPolicyStatus status) {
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

    public boolean canMoveTo(ProvisionPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ProvisionPolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) quantity - (double) windowDays) * 100.0) / 100.0;
    }

    public ProvisionPolicy copy() {
        return new ProvisionPolicy(code, title, discount, quantity, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
