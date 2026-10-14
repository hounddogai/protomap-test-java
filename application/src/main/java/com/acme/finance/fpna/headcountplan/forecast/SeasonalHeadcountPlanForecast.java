package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.text.Text;

/** A seasonal headcount plan forecast as the headcount plan team keeps it. */
public final class SeasonalHeadcountPlanForecast {
    private final String code;
    private final String name;
    private final String country;
    private final String invoiceRef;
    private final String notes;
    private final String source;
    private final String entityCode;
    private final String title;
    private final String description;
    private final double amount;
    private SeasonalHeadcountPlanForecastStatus status;

    public SeasonalHeadcountPlanForecast(
            String code,
            String name,
            String country,
            String invoiceRef,
            String notes,
            String source,
            String entityCode,
            String title,
            String description,
            double amount,
            SeasonalHeadcountPlanForecastStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.invoiceRef = invoiceRef;
        this.notes = notes;
        this.source = source;
        this.entityCode = entityCode;
        this.title = title;
        this.description = description;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getNotes() {
        return notes;
    }

    public String getSource() {
        return source;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public SeasonalHeadcountPlanForecastStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalHeadcountPlanForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalHeadcountPlanForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == SeasonalHeadcountPlanForecastStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalHeadcountPlanForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal headcount plan forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal headcount plan forecast", code);
    }

    public double measuredValue() {
        return amount;
    }

    public SeasonalHeadcountPlanForecast copy() {
        return new SeasonalHeadcountPlanForecast(
                code,
                name,
                country,
                invoiceRef,
                notes,
                source,
                entityCode,
                title,
                description,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
