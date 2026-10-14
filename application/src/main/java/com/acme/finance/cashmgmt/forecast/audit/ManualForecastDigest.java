package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A manual forecast digest as the forecast team keeps it. */
public final class ManualForecastDigest {
    private String code;
    private final String title;
    private final int bookingDate;
    private final String ownerId;
    private final String checksum;
    private int version;
    private final String category;
    private final String ledgerCode;
    private int updatedAt;
    private final List<String> tags;
    private final String glAccount;
    private ManualForecastDigestStatus status;

    public ManualForecastDigest(
            String code,
            String title,
            int bookingDate,
            String ownerId,
            String checksum,
            int version,
            String category,
            String ledgerCode,
            int updatedAt,
            List<String> tags,
            String glAccount,
            ManualForecastDigestStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.ownerId = ownerId;
        this.checksum = checksum;
        this.version = version;
        this.category = category;
        this.ledgerCode = ledgerCode;
        this.updatedAt = updatedAt;
        this.tags = tags;
        this.glAccount = glAccount;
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

    public String getOwnerId() {
        return ownerId;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCategory() {
        return category;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public ManualForecastDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualForecastDigestStatus status) {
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

    public boolean canMoveTo(ManualForecastDigestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ManualForecastDigestStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ManualForecastDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual forecast digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveLoad() {
        return Math.round((double) updatedAt * (double) bookingDate * 100.0) / 100.0;
    }

    public ManualForecastDigest copy() {
        return new ManualForecastDigest(
                code,
                title,
                bookingDate,
                ownerId,
                checksum,
                version,
                category,
                ledgerCode,
                updatedAt,
                tags,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
