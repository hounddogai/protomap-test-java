package com.acme.finance.taxops.taxlot.metric;

import com.acme.finance.kit.text.Text;

/** The record of a tiered tax lot tier and its current status. */
public final class TieredTaxLotTier {
    private String code;
    private final String title;
    private final String phone;
    private double margin;
    private String locale;
    private TieredTaxLotTierStatus status;

    public TieredTaxLotTier(
            String code,
            String title,
            String phone,
            double margin,
            String locale,
            TieredTaxLotTierStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.margin = margin;
        this.locale = locale;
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

    public String getPhone() {
        return phone;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public TieredTaxLotTierStatus getStatus() {
        return status;
    }

    public void setStatus(TieredTaxLotTierStatus status) {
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

    public boolean canMoveTo(TieredTaxLotTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TieredTaxLotTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered tax lot tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return margin;
    }

    public TieredTaxLotTier copy() {
        return new TieredTaxLotTier(code, title, phone, margin, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
