package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.text.Text;

/** One purchase card forecast, with what the planners need to act on it. */
public final class PurchaseCardForecast {
    private String code;
    private String title;
    private String fiscalPeriod;
    private int sequence;
    private double ratio;
    private int version;
    private final String locale;
    private PurchaseCardForecastStatus status;

    public PurchaseCardForecast(
            String code,
            String title,
            String fiscalPeriod,
            int sequence,
            double ratio,
            int version,
            String locale,
            PurchaseCardForecastStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.sequence = sequence;
        this.ratio = ratio;
        this.version = version;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLocale() {
        return locale;
    }

    public PurchaseCardForecastStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PurchaseCardForecastStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PurchaseCardForecastStatus.PUBLISHED || next == PurchaseCardForecastStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PurchaseCardForecastStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "purchase card forecast", code);
    }

    public double netValue() {
        return Math.round((ratio + (double) sequence) * 100.0) / 100.0;
    }

    public PurchaseCardForecast copy() {
        return new PurchaseCardForecast(code, title, fiscalPeriod, sequence, ratio, version, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
