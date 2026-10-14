package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.text.Text;

/** One tax lot forecast, with what the planners need to act on it. */
public final class TaxLotForecast {
    private final String code;
    private String title;
    private String contactEmail;
    private String counterparty;
    private double amount;
    private final String source;
    private TaxLotForecastStatus status;

    public TaxLotForecast(
            String code,
            String title,
            String contactEmail,
            String counterparty,
            double amount,
            String source,
            TaxLotForecastStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.counterparty = counterparty;
        this.amount = amount;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getSource() {
        return source;
    }

    public TaxLotForecastStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotForecastStatus status) {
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

    public boolean canMoveTo(TaxLotForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TaxLotForecastStatus.PENDING;
            }
            case PENDING -> {
                return next == TaxLotForecastStatus.ACTIVE || next == TaxLotForecastStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == TaxLotForecastStatus.SUSPENDED || next == TaxLotForecastStatus.CLOSED;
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

    public void moveTo(TaxLotForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return amount;
    }

    public TaxLotForecast copy() {
        return new TaxLotForecast(code, title, contactEmail, counterparty, amount, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
