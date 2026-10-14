package com.acme.finance.credit.rating.draft;

import com.acme.finance.kit.text.Text;

/** A lenient rating forecast as the rating team keeps it. */
public final class LenientRatingForecast {
    private String code;
    private final String title;
    private int quantity;
    private final String phone;
    private final double margin;
    private LenientRatingForecastStatus status;

    public LenientRatingForecast(
            String code,
            String title,
            int quantity,
            String phone,
            double margin,
            LenientRatingForecastStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.phone = phone;
        this.margin = margin;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPhone() {
        return phone;
    }

    public double getMargin() {
        return margin;
    }

    public LenientRatingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRatingForecastStatus status) {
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

    public boolean canMoveTo(LenientRatingForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LenientRatingForecastStatus.REJECTED;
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

    public void moveTo(LenientRatingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient rating forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "lenient rating forecast", code);
    }

    public double netValue() {
        return Math.round(((double) quantity - margin) * 100.0) / 100.0;
    }

    public LenientRatingForecast copy() {
        return new LenientRatingForecast(code, title, quantity, phone, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
