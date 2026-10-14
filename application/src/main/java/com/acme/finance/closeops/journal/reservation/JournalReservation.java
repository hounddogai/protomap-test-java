package com.acme.finance.closeops.journal.reservation;

import com.acme.finance.kit.text.Text;

/** A journal reservation as the journal team keeps it. */
public final class JournalReservation {
    private String code;
    private final String title;
    private final int bookingDate;
    private String phone;
    private int revision;
    private String invoiceRef;
    private final double margin;
    private int version;
    private final int windowDays;
    private final String unit;
    private JournalReservationStatus status;

    public JournalReservation(
            String code,
            String title,
            int bookingDate,
            String phone,
            int revision,
            String invoiceRef,
            double margin,
            int version,
            int windowDays,
            String unit,
            JournalReservationStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.phone = phone;
        this.revision = revision;
        this.invoiceRef = invoiceRef;
        this.margin = margin;
        this.version = version;
        this.windowDays = windowDays;
        this.unit = unit;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getMargin() {
        return margin;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getUnit() {
        return unit;
    }

    public JournalReservationStatus getStatus() {
        return status;
    }

    public void setStatus(JournalReservationStatus status) {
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

    public boolean canMoveTo(JournalReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == JournalReservationStatus.WITHDRAWN;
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

    public void moveTo(JournalReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedValue() {
        return Math.round(margin * (double) version * 100.0) / 100.0;
    }

    public JournalReservation copy() {
        return new JournalReservation(
                code,
                title,
                bookingDate,
                phone,
                revision,
                invoiceRef,
                margin,
                version,
                windowDays,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
