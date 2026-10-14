package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.text.Text;

/** One filing checkpoint, with what the planners need to act on it. */
public final class FilingCheckpoint {
    private final String code;
    private final String name;
    private final String externalRef;
    private final String ledgerCode;
    private final String segment;
    private final double discount;
    private final int durationMinutes;
    private final String glAccount;
    private final String source;
    private final String locale;
    private final double threshold;
    private FilingCheckpointStatus status;

    public FilingCheckpoint(
            String code,
            String name,
            String externalRef,
            String ledgerCode,
            String segment,
            double discount,
            int durationMinutes,
            String glAccount,
            String source,
            String locale,
            double threshold,
            FilingCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.externalRef = externalRef;
        this.ledgerCode = ledgerCode;
        this.segment = segment;
        this.discount = discount;
        this.durationMinutes = durationMinutes;
        this.glAccount = glAccount;
        this.source = source;
        this.locale = locale;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSegment() {
        return segment;
    }

    public double getDiscount() {
        return discount;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSource() {
        return source;
    }

    public String getLocale() {
        return locale;
    }

    public double getThreshold() {
        return threshold;
    }

    public FilingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(FilingCheckpointStatus status) {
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

    public boolean canMoveTo(FilingCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FilingCheckpointStatus.VALIDATED || next == FilingCheckpointStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == FilingCheckpointStatus.RETIRED;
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

    public void moveTo(FilingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round((discount - (double) durationMinutes) * 100.0) / 100.0;
    }

    public FilingCheckpoint copy() {
        return new FilingCheckpoint(
                code,
                name,
                externalRef,
                ledgerCode,
                segment,
                discount,
                durationMinutes,
                glAccount,
                source,
                locale,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
