package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.text.Text;

/** One exposure template, with what the planners need to act on it. */
public final class ExposureTemplate {
    private final String code;
    private final String name;
    private final double rate;
    private final String locale;
    private final double principal;
    private int revision;
    private int createdAt;
    private final int sequence;
    private final int bookingDate;
    private final double amount;
    private ExposureTemplateStatus status;

    public ExposureTemplate(
            String code,
            String name,
            double rate,
            String locale,
            double principal,
            int revision,
            int createdAt,
            int sequence,
            int bookingDate,
            double amount,
            ExposureTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.locale = locale;
        this.principal = principal;
        this.revision = revision;
        this.createdAt = createdAt;
        this.sequence = sequence;
        this.bookingDate = bookingDate;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public String getLocale() {
        return locale;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getSequence() {
        return sequence;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getAmount() {
        return amount;
    }

    public ExposureTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ExposureTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ExposureTemplateStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ExposureTemplateStatus.REVOKED || next == ExposureTemplateStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ExposureTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round((rate - (double) revision) * 100.0) / 100.0;
    }

    public ExposureTemplate copy() {
        return new ExposureTemplate(
                code,
                name,
                rate,
                locale,
                principal,
                revision,
                createdAt,
                sequence,
                bookingDate,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
