package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;

/** One primary rating window, with what the planners need to act on it. */
public final class PrimaryRatingWindow {
    private final String code;
    private String name;
    private String entityCode;
    private String locale;
    private final String phone;
    private final String costCenter;
    private final int quantity;
    private PrimaryRatingWindowStatus status;

    public PrimaryRatingWindow(
            String code,
            String name,
            String entityCode,
            String locale,
            String phone,
            String costCenter,
            int quantity,
            PrimaryRatingWindowStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.locale = locale;
        this.phone = phone;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getPhone() {
        return phone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public PrimaryRatingWindowStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRatingWindowStatus status) {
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

    public boolean canMoveTo(PrimaryRatingWindowStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PrimaryRatingWindowStatus.DONE;
            }
            case RUNNING -> {
                return next == PrimaryRatingWindowStatus.DONE || next == PrimaryRatingWindowStatus.FAILED;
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

    public void moveTo(PrimaryRatingWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary rating window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PrimaryRatingWindow copy() {
        return new PrimaryRatingWindow(code, name, entityCode, locale, phone, costCenter, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
