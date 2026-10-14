package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pending headcount plan ledger as the headcount plan team keeps it. */
public final class PendingHeadcountPlanLedger {
    private final String code;
    private String title;
    private final List<String> tags;
    private final int bookingDate;
    private final int sequence;
    private final boolean visible;
    private int startsAt;
    private final int endsAt;
    private final String unit;
    private String contactEmail;
    private PendingHeadcountPlanLedgerStatus status;

    public PendingHeadcountPlanLedger(
            String code,
            String title,
            List<String> tags,
            int bookingDate,
            int sequence,
            boolean visible,
            int startsAt,
            int endsAt,
            String unit,
            String contactEmail,
            PendingHeadcountPlanLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.bookingDate = bookingDate;
        this.sequence = sequence;
        this.visible = visible;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.unit = unit;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public String getUnit() {
        return unit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public PendingHeadcountPlanLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PendingHeadcountPlanLedgerStatus status) {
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

    public boolean canMoveTo(PendingHeadcountPlanLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PendingHeadcountPlanLedgerStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PendingHeadcountPlanLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending headcount plan ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(((double) startsAt + (double) sequence) * 100.0) / 100.0;
    }

    public PendingHeadcountPlanLedger copy() {
        return new PendingHeadcountPlanLedger(
                code,
                title,
                tags,
                bookingDate,
                sequence,
                visible,
                startsAt,
                endsAt,
                unit,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
