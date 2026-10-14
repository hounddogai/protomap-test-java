package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule cycle and its current status. */
public final class PaymentScheduleCycle {
    private String code;
    private String title;
    private int version;
    private int windowDays;
    private final int quantity;
    private final double exposure;
    private final double discount;
    private PaymentScheduleCycleStatus status;

    public PaymentScheduleCycle(
            String code,
            String title,
            int version,
            int windowDays,
            int quantity,
            double exposure,
            double discount,
            PaymentScheduleCycleStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.windowDays = windowDays;
        this.quantity = quantity;
        this.exposure = exposure;
        this.discount = discount;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getExposure() {
        return exposure;
    }

    public double getDiscount() {
        return discount;
    }

    public PaymentScheduleCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleCycleStatus status) {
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

    public boolean canMoveTo(PaymentScheduleCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PaymentScheduleCycleStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PaymentScheduleCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "payment schedule cycle", code);
    }

    public double effectiveVolume() {
        return Math.round(exposure * discount * 100.0) / 100.0;
    }

    public PaymentScheduleCycle copy() {
        return new PaymentScheduleCycle(code, title, version, windowDays, quantity, exposure, discount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
