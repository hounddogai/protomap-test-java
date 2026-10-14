package com.acme.finance.ops.revrecexporter;

import com.acme.admissions.v1.AdmissionServiceGrpc;
import com.acme.admissions.v1.CloneAdmissionRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ClaimValidationServiceGrpc;
import com.acme.insurance.v1.GetClaimRulesRequest;
import com.acme.ratelimiting.v1.GetRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.admissions.v1.AdmissionService/CloneAdmission and hands what it keeps to the handoff of its kind. */
final class HandOffAdmissionKind {
    private HandOffAdmissionKind() {}

    /** What the job keeps of each CloneAdmission response. */
    record Entry(String kind, String correlationId, String admissionId, String source) {}

    /** Where the job hands each row. */
    interface Handoff {
        void write(Entry row);
    }

    /** Sends rows to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitHandoff implements Handoff {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitHandoff(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        public void write(Entry row) {
            stub.getRateLimit(GetRateLimitRequest.newBuilder().setRateLimitId(row.source()).build());
        }
    }

    /** Writes rows to acme.insurance.v1.ClaimValidationService. */
    static final class ClaimValidationHandoff implements Handoff {
        private final ClaimValidationServiceGrpc.ClaimValidationServiceBlockingStub stub;

        ClaimValidationHandoff(ChannelRegistry channels) {
            this.stub = ClaimValidationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimValidationService"));
        }

        @Override
        public void write(Entry row) {
            stub.getClaimRules(GetClaimRulesRequest.newBuilder().setClaimId(row.admissionId()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = AdmissionServiceGrpc.newBlockingStub(channels.lookup("acme.admissions.v1.AdmissionService"));
        var found = upstream.cloneAdmission(CloneAdmissionRequest.newBuilder().setRequestId("live-hand-off-admission-kind").build());
        Entry row = new Entry(
                Text.normalize(found.getAdmission().getKind()),
                Text.normalize(found.getResult().getCorrelationId()),
                Text.normalize(found.getAdmission().getAdmissionId()),
                found.getAdmission().getSource());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "rate-limit", () -> new RateLimitHandoff(channels),
                "claim-validation", () -> new ClaimValidationHandoff(channels));
        factories.get("rate-limit").get().write(row);
    }
}
