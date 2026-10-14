package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;

/** A fund digest. Its code is unique within a tenant. */
public final class FundDigest {
    private final String code;
    private final String title;
    private final String contactEmail;
    private final int capacity;
    private int version;
    private final boolean active;
    private FundDigestStatus status;

    public FundDigest(
            String code,
            String title,
            String contactEmail,
            int capacity,
            int version,
            boolean active,
            FundDigestStatus status) {
        this.code = code;
        this.title = title;
        this.contactEmail = contactEmail;
        this.capacity = capacity;
        this.version = version;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isActive() {
        return active;
    }

    public FundDigestStatus getStatus() {
        return status;
    }

    public void setStatus(FundDigestStatus status) {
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

    public boolean canMoveTo(FundDigestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == FundDigestStatus.DONE || next == FundDigestStatus.FAILED;
            }
            case DONE -> {
                return next == FundDigestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FundDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round((double) capacity * (double) version * 100.0) / 100.0;
    }

    public FundDigest copy() {
        return new FundDigest(code, title, contactEmail, capacity, version, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
