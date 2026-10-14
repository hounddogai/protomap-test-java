package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.text.Text;

/** A filing forecast as the filing team keeps it. */
public final class FilingForecast {
    private String code;
    private final String title;
    private int createdAt;
    private int expiresAt;
    private final String contactEmail;
    private int durationMinutes;
    private int version;
    private final String invoiceRef;
    private FilingForecastStatus status;

    public FilingForecast(
            String code,
            String title,
            int createdAt,
            int expiresAt,
            String contactEmail,
            int durationMinutes,
            int version,
            String invoiceRef,
            FilingForecastStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        this.contactEmail = contactEmail;
        this.durationMinutes = durationMinutes;
        this.version = version;
        this.invoiceRef = invoiceRef;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public FilingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(FilingForecastStatus status) {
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

    public boolean canMoveTo(FilingForecastStatus next) {
        switch (status) {
            case IDLE -> {
                return next == FilingForecastStatus.WARMING || next == FilingForecastStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == FilingForecastStatus.STOPPED;
            }
            case DRAINING -> {
                return next == FilingForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FilingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "filing forecast", code);
    }

    public double effectiveLoad() {
        return Math.round((double) version * (double) expiresAt * 100.0) / 100.0;
    }

    public FilingForecast copy() {
        return new FilingForecast(
                code,
                title,
                createdAt,
                expiresAt,
                contactEmail,
                durationMinutes,
                version,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
