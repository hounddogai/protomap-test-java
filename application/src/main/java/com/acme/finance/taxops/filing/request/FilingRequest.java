package com.acme.finance.taxops.filing.request;

import com.acme.finance.kit.text.Text;

/** A filing request. Its code is unique within a tenant. */
public final class FilingRequest {
    private String code;
    private String title;
    private final String locale;
    private final String checksum;
    private final double principal;
    private final String contactEmail;
    private final double floorValue;
    private final int bookingDate;
    private int quantity;
    private final double ratio;
    private final double interestRate;
    private FilingRequestStatus status;

    public FilingRequest(
            String code,
            String title,
            String locale,
            String checksum,
            double principal,
            String contactEmail,
            double floorValue,
            int bookingDate,
            int quantity,
            double ratio,
            double interestRate,
            FilingRequestStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.checksum = checksum;
        this.principal = principal;
        this.contactEmail = contactEmail;
        this.floorValue = floorValue;
        this.bookingDate = bookingDate;
        this.quantity = quantity;
        this.ratio = ratio;
        this.interestRate = interestRate;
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

    public String getLocale() {
        return locale;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getRatio() {
        return ratio;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public FilingRequestStatus getStatus() {
        return status;
    }

    public void setStatus(FilingRequestStatus status) {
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

    public boolean canMoveTo(FilingRequestStatus next) {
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
                return next == FilingRequestStatus.PUBLISHED || next == FilingRequestStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "filing request", code);
    }

    public double projectedValue() {
        return Math.round(principal * interestRate * 100.0) / 100.0;
    }

    public FilingRequest copy() {
        return new FilingRequest(
                code,
                title,
                locale,
                checksum,
                principal,
                contactEmail,
                floorValue,
                bookingDate,
                quantity,
                ratio,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
