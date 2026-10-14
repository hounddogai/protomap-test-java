package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.text.Text;

/** One credit line summary, with what the planners need to act on it. */
public final class CreditLineSummary {
    private String code;
    private String name;
    private double threshold;
    private String locale;
    private final double ratio;
    private final double minimum;
    private CreditLineSummaryStatus status;

    public CreditLineSummary(
            String code,
            String name,
            double threshold,
            String locale,
            double ratio,
            double minimum,
            CreditLineSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.locale = locale;
        this.ratio = ratio;
        this.minimum = minimum;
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

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMinimum() {
        return minimum;
    }

    public CreditLineSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineSummaryStatus status) {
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

    public boolean canMoveTo(CreditLineSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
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

    public void moveTo(CreditLineSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netLoad() {
        return Math.round(threshold * ratio * 100.0) / 100.0;
    }

    public CreditLineSummary copy() {
        return new CreditLineSummary(code, name, threshold, locale, ratio, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
