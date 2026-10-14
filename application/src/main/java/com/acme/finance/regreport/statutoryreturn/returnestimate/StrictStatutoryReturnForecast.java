package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;

/** A strict statutory return forecast. Its code is unique within a tenant. */
public final class StrictStatutoryReturnForecast {
    private final String code;
    private String title;
    private double discount;
    private String costCenter;
    private final String country;
    private final String timezone;
    private final String invoiceRef;
    private final String reviewer;
    private final double margin;
    private StrictStatutoryReturnForecastStatus status;

    public StrictStatutoryReturnForecast(
            String code,
            String title,
            double discount,
            String costCenter,
            String country,
            String timezone,
            String invoiceRef,
            String reviewer,
            double margin,
            StrictStatutoryReturnForecastStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.costCenter = costCenter;
        this.country = country;
        this.timezone = timezone;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.margin = margin;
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

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getCountry() {
        return country;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public StrictStatutoryReturnForecastStatus getStatus() {
        return status;
    }

    public void setStatus(StrictStatutoryReturnForecastStatus status) {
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

    public boolean canMoveTo(StrictStatutoryReturnForecastStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == StrictStatutoryReturnForecastStatus.DONE || next == StrictStatutoryReturnForecastStatus.FAILED;
            }
            case DONE -> {
                return next == StrictStatutoryReturnForecastStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(StrictStatutoryReturnForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict statutory return forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedTotal() {
        return Math.round(margin * discount * 100.0) / 100.0;
    }

    public StrictStatutoryReturnForecast copy() {
        return new StrictStatutoryReturnForecast(
                code,
                title,
                discount,
                costCenter,
                country,
                timezone,
                invoiceRef,
                reviewer,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
