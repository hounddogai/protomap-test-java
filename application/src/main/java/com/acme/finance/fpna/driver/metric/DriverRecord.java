package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One driver record, with what the planners need to act on it. */
public final class DriverRecord {
    private final String code;
    private String name;
    private final String locale;
    private int retries;
    private final double score;
    private String contactEmail;
    private final String ledgerCode;
    private final String glAccount;
    private final List<String> tags;
    private final double taxRate;
    private DriverRecordStatus status;

    public DriverRecord(
            String code,
            String name,
            String locale,
            int retries,
            double score,
            String contactEmail,
            String ledgerCode,
            String glAccount,
            List<String> tags,
            double taxRate,
            DriverRecordStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.retries = retries;
        this.score = score;
        this.contactEmail = contactEmail;
        this.ledgerCode = ledgerCode;
        this.glAccount = glAccount;
        this.tags = tags;
        this.taxRate = taxRate;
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

    public String getLocale() {
        return locale;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getScore() {
        return score;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public DriverRecordStatus getStatus() {
        return status;
    }

    public void setStatus(DriverRecordStatus status) {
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

    public boolean canMoveTo(DriverRecordStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DriverRecordStatus.ACTIVE || next == DriverRecordStatus.CLOSED;
            }
            case PENDING -> {
                return next == DriverRecordStatus.SUSPENDED || next == DriverRecordStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == DriverRecordStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == DriverRecordStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DriverRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "driver record", code);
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
        return Math.round(((double) retries - taxRate) * 100.0) / 100.0;
    }

    public DriverRecord copy() {
        return new DriverRecord(
                code,
                name,
                locale,
                retries,
                score,
                contactEmail,
                ledgerCode,
                glAccount,
                tags,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
