package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.text.Text;

/** A capped standalone price template. Its code is unique within a tenant. */
public final class CappedStandalonePriceTemplate {
    private final String code;
    private String name;
    private final double maximum;
    private String externalRef;
    private String ledgerCode;
    private int startsAt;
    private final String entityCode;
    private final String contactEmail;
    private final String unit;
    private final String notes;
    private int bookingDate;
    private CappedStandalonePriceTemplateStatus status;

    public CappedStandalonePriceTemplate(
            String code,
            String name,
            double maximum,
            String externalRef,
            String ledgerCode,
            int startsAt,
            String entityCode,
            String contactEmail,
            String unit,
            String notes,
            int bookingDate,
            CappedStandalonePriceTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.externalRef = externalRef;
        this.ledgerCode = ledgerCode;
        this.startsAt = startsAt;
        this.entityCode = entityCode;
        this.contactEmail = contactEmail;
        this.unit = unit;
        this.notes = notes;
        this.bookingDate = bookingDate;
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

    public double getMaximum() {
        return maximum;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getUnit() {
        return unit;
    }

    public String getNotes() {
        return notes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public CappedStandalonePriceTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CappedStandalonePriceTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedStandalonePriceTemplateStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CappedStandalonePriceTemplateStatus.REOPENED || next == CappedStandalonePriceTemplateStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedStandalonePriceTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped standalone price template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedVolume() {
        return Math.round((double) startsAt * maximum * 100.0) / 100.0;
    }

    public CappedStandalonePriceTemplate copy() {
        return new CappedStandalonePriceTemplate(
                code,
                name,
                maximum,
                externalRef,
                ledgerCode,
                startsAt,
                entityCode,
                contactEmail,
                unit,
                notes,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
