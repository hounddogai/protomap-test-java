package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.text.Text;

/** A lenient spend limit forecast as the spend limit team keeps it. */
public final class LenientSpendLimitForecast {
    private final String code;
    private final String label;
    private final String locale;
    private final String phone;
    private final String name;
    private final int sequence;
    private LenientSpendLimitForecastStatus status;

    public LenientSpendLimitForecast(
            String code,
            String label,
            String locale,
            String phone,
            String name,
            int sequence,
            LenientSpendLimitForecastStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.phone = phone;
        this.name = name;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public String getPhone() {
        return phone;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public LenientSpendLimitForecastStatus getStatus() {
        return status;
    }

    public void setStatus(LenientSpendLimitForecastStatus status) {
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

    public boolean canMoveTo(LenientSpendLimitForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientSpendLimitForecastStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientSpendLimitForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient spend limit forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient spend limit forecast", code);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public LenientSpendLimitForecast copy() {
        return new LenientSpendLimitForecast(code, label, locale, phone, name, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
