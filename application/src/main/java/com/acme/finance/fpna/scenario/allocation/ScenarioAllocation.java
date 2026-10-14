package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a scenario allocation and its current status. */
public final class ScenarioAllocation {
    private String code;
    private final String name;
    private final double amount;
    private int windowDays;
    private String invoiceRef;
    private int endsAt;
    private final double fxRate;
    private final double discount;
    private final int bookingDate;
    private final double exposure;
    private ScenarioAllocationStatus status;

    public ScenarioAllocation(
            String code,
            String name,
            double amount,
            int windowDays,
            String invoiceRef,
            int endsAt,
            double fxRate,
            double discount,
            int bookingDate,
            double exposure,
            ScenarioAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.amount = amount;
        this.windowDays = windowDays;
        this.invoiceRef = invoiceRef;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.discount = discount;
        this.bookingDate = bookingDate;
        this.exposure = exposure;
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

    public double getAmount() {
        return amount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getDiscount() {
        return discount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getExposure() {
        return exposure;
    }

    public ScenarioAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioAllocationStatus status) {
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

    public boolean canMoveTo(ScenarioAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScenarioAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round((exposure - discount) * 100.0) / 100.0;
    }

    public ScenarioAllocation copy() {
        return new ScenarioAllocation(
                code,
                name,
                amount,
                windowDays,
                invoiceRef,
                endsAt,
                fxRate,
                discount,
                bookingDate,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
