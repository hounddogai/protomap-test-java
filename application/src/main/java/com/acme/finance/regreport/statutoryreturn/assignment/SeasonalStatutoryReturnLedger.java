package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One seasonal statutory return ledger, with what the planners need to act on it. */
public final class SeasonalStatutoryReturnLedger {
    private final String code;
    private String label;
    private double interestRate;
    private String checksum;
    private final int durationMinutes;
    private final String costCenter;
    private final String name;
    private final String ownerId;
    private final String ledgerCode;
    private final boolean visible;
    private final List<String> tags;
    private SeasonalStatutoryReturnLedgerStatus status;

    public SeasonalStatutoryReturnLedger(
            String code,
            String label,
            double interestRate,
            String checksum,
            int durationMinutes,
            String costCenter,
            String name,
            String ownerId,
            String ledgerCode,
            boolean visible,
            List<String> tags,
            SeasonalStatutoryReturnLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.checksum = checksum;
        this.durationMinutes = durationMinutes;
        this.costCenter = costCenter;
        this.name = name;
        this.ownerId = ownerId;
        this.ledgerCode = ledgerCode;
        this.visible = visible;
        this.tags = tags;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public boolean isVisible() {
        return visible;
    }

    public List<String> getTags() {
        return tags;
    }

    public SeasonalStatutoryReturnLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalStatutoryReturnLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalStatutoryReturnLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SeasonalStatutoryReturnLedgerStatus.SCHEDULED || next == SeasonalStatutoryReturnLedgerStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == SeasonalStatutoryReturnLedgerStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalStatutoryReturnLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal statutory return ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedLoad() {
        return Math.round(interestRate * (double) durationMinutes * 100.0) / 100.0;
    }

    public SeasonalStatutoryReturnLedger copy() {
        return new SeasonalStatutoryReturnLedger(
                code,
                label,
                interestRate,
                checksum,
                durationMinutes,
                costCenter,
                name,
                ownerId,
                ledgerCode,
                visible,
                tags,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
